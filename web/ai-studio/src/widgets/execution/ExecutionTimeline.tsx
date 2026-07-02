import { Card, CardContent, List, ListItem, ListItemText, Typography } from "@mui/material";

const timeline = [
  { event: "Execution queued", time: "12:01:02" },
  { event: "Node prompt.render started", time: "12:01:05" },
  { event: "Node tool.fetchCustomer completed", time: "12:01:10" },
  { event: "Execution completed", time: "12:01:26" }
];

export function ExecutionTimeline() {
  return (
    <Card>
      <CardContent>
        <Typography variant="h5" sx={{ mb: 1 }}>Execution Timeline</Typography>
        <List dense>
          {timeline.map((item) => (
            <ListItem key={`${item.event}-${item.time}`}>
              <ListItemText primary={item.event} secondary={item.time} />
            </ListItem>
          ))}
        </List>
      </CardContent>
    </Card>
  );
}
