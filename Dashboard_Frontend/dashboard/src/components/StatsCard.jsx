import React from "react";
import { Card, CardContent, Typography } from "@mui/material";

function StatsCard({ title, value }) {
  return (
    <Card elevation={4} sx={{ borderRadius: 3 }}>
      <CardContent>
        <Typography variant="h6" color="text.secondary">
          {title}
        </Typography>
        <Typography variant="h4" mt={1}>
          {value}
        </Typography>
      </CardContent>
    </Card>
  );
}

export default StatsCard;