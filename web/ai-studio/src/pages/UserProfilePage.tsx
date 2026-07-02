import { Avatar, Card, CardContent, Stack, Typography } from "@mui/material";
import { useSessionStore } from "@/stores/sessionStore";

export default function UserProfilePage() {
  const name = useSessionStore((state) => state.userName);
  const role = useSessionStore((state) => state.role);

  return (
    <Stack spacing={2}>
      <Typography variant="h4">User Profile</Typography>
      <Card>
        <CardContent>
          <Stack direction="row" spacing={2} alignItems="center">
            <Avatar sx={{ width: 56, height: 56 }}>{name.charAt(0)}</Avatar>
            <Stack>
              <Typography variant="h6">{name}</Typography>
              <Typography color="text.secondary">Role: {role}</Typography>
            </Stack>
          </Stack>
        </CardContent>
      </Card>
    </Stack>
  );
}
