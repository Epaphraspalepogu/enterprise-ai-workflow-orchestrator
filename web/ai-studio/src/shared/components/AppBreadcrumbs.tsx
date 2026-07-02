import NavigateNextIcon from "@mui/icons-material/NavigateNext";
import { Breadcrumbs, Link, Typography } from "@mui/material";
import { useMemo } from "react";
import { Link as RouterLink, useLocation } from "react-router-dom";

export function AppBreadcrumbs() {
  const location = useLocation();
  const parts = useMemo(() => location.pathname.split("/").filter(Boolean), [location.pathname]);

  return (
    <Breadcrumbs separator={<NavigateNextIcon fontSize="small" />}>
      <Link component={RouterLink} underline="hover" to="/dashboard">Home</Link>
      {parts.map((part, index) => {
        const target = `/${parts.slice(0, index + 1).join("/")}`;
        const label = part.charAt(0).toUpperCase() + part.slice(1);
        const isLast = index === parts.length - 1;
        return isLast ? (
          <Typography color="text.primary" key={target}>{label}</Typography>
        ) : (
          <Link component={RouterLink} underline="hover" to={target} key={target}>{label}</Link>
        );
      })}
    </Breadcrumbs>
  );
}
