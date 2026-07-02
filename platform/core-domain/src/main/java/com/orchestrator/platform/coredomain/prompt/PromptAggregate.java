package com.orchestrator.platform.coredomain.prompt;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class PromptAggregate extends AggregateRoot {

    private static final Pattern VARIABLE_PATTERN = Pattern.compile("\\{\\{\\s*([a-zA-Z0-9_]+)\\s*}}");

    private final PromptId promptId;
    private final WorkspaceId workspaceId;
    private String template;
    private Set<String> variables;
    private Set<String> tags;
    private Set<String> categories;
    private UserId owner;
    private Version version;
    private PromptApprovalStatus status;

    public PromptAggregate(PromptId promptId,
                           WorkspaceId workspaceId,
                           String template,
                           Set<String> variables,
                           Set<String> tags,
                           Set<String> categories,
                           UserId owner,
                           Version version,
                           Instant createdAt) {
        super(new EntityId(promptId.value()), 0L, createdAt, owner.value());
        this.promptId = promptId;
        this.workspaceId = workspaceId;
        this.template = requireNonBlank(template, "template");
        this.variables = Set.copyOf(variables);
        this.tags = Set.copyOf(tags);
        this.categories = Set.copyOf(categories);
        this.owner = owner;
        this.version = version;
        this.status = PromptApprovalStatus.DRAFT;
        validateTemplateVariables();
    }

    public void submitForApproval() {
        if (status != PromptApprovalStatus.DRAFT) {
            throw new IllegalStateException("only draft prompts can be submitted for approval");
        }
        status = PromptApprovalStatus.PENDING_APPROVAL;
    }

    public void approve() {
        if (status != PromptApprovalStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("prompt must be pending approval");
        }
        status = PromptApprovalStatus.APPROVED;
    }

    public void publish(Instant when) {
        if (status != PromptApprovalStatus.APPROVED) {
            throw new IllegalStateException("prompt must be approved before publishing");
        }
        status = PromptApprovalStatus.PUBLISHED;
        registerEvent(new DomainEvents.PromptPublished(promptId.value(), version, "tenant", workspaceId.value(), "project", when));
    }

    public void validateTemplateVariables() {
        Matcher matcher = VARIABLE_PATTERN.matcher(template);
        while (matcher.find()) {
            if (!variables.contains(matcher.group(1))) {
                throw new IllegalStateException("prompt template variable not declared: " + matcher.group(1));
            }
        }
    }

    public PromptApprovalStatus status() {
        return status;
    }
}