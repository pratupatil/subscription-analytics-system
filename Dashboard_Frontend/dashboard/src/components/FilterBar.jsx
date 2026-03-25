import React from "react";
import { Box, FormControl, InputLabel, Select, MenuItem } from "@mui/material";

function FilterBar({ filters, setFilters }) {
  return (
    <Box display="flex" justifyContent="center" mt={2}>
      <FormControl sx={{ minWidth: 200, backgroundColor: "white" }}>
        <Select
          value={filters.provider}
          displayEmpty
          inputProps={{ 'aria-label': 'Without label' }}
          onChange={(e) =>
            setFilters({ ...filters, provider: e.target.value })
          }
        >
          <MenuItem value="">All</MenuItem>
          <MenuItem value="AWS">AWS</MenuItem>
          <MenuItem value="HubSpot">HubSpot</MenuItem>
        </Select>
      </FormControl>
    </Box>
  );
}

export default FilterBar;