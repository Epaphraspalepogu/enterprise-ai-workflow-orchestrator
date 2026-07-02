import Editor from "@monaco-editor/react";
import { Card, CardContent, Stack, Typography } from "@mui/material";

interface PromptEditorProps {
  content: string;
}

export function PromptEditor({ content }: PromptEditorProps) {
  return (
    <Card>
      <CardContent>
        <Stack spacing={1}>
          <Typography variant="h6">Prompt Editor</Typography>
          <Editor
            height="380px"
            defaultLanguage="markdown"
            value={content}
            options={{ minimap: { enabled: false }, fontSize: 14 }}
          />
        </Stack>
      </CardContent>
    </Card>
  );
}
