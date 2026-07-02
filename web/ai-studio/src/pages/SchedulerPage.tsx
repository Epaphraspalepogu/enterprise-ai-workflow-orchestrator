import { Card, CardContent, List, ListItem, ListItemText, Stack, Typography } from "@mui/material";

const schedules = [
  { name: "Daily retraining", cron: "0 2 * * *", next: "02:00 UTC" },
  { name: "Hourly SLA checks", cron: "0 * * * *", next: "13:00 UTC" },
  { name: "Weekly drift analysis", cron: "0 5 * * 1", next: "Monday 05:00 UTC" }
];

export default function SchedulerPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Scheduler</Typography>
      <Card>
        <CardContent>
          <List>
            {schedules.map((schedule) => (
              <ListItem key={schedule.name}>
                <ListItemText primary={schedule.name} secondary={`${schedule.cron} | Next run: ${schedule.next}`} />
              </ListItem>
            ))}
          </List>
        </CardContent>
      </Card>
    </Stack>
  );
}
