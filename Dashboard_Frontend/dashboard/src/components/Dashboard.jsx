import React, { useEffect, useState } from "react";
import axios from "axios";
import { Container, Typography, Grid, Box, Paper } from "@mui/material";

import StatsCard from "./StatsCard";
import Charts from "./Charts";
import DataTable from "./DataTable";
import FilterBar from "./FilterBar";

function Dashboard() {
  const [data, setData] = useState({
    cost: 0,
    usage: 0,
    avg: 0,
  });

  const [tableData, setTableData] = useState([]);
  const [filters, setFilters] = useState({ provider: "" });

  useEffect(() => {
    fetchData();
  }, [filters]);

  const fetchData = async () => {
    try {
      const cost = await axios.get(
        `http://localhost:8080/api/total-cost?provider=${filters.provider}`,
      );

      const usage = await axios.get(
        `http://localhost:8080/api/total-usage?provider=${filters.provider}`,
      );

      const avg = await axios.get(
        `http://localhost:8080/api/average?provider=${filters.provider}`,
      );

      const all = await axios.get(
        `http://localhost:8080/api/usage?provider=${filters.provider}`,
      );

      setData({
        cost: cost.data,
        usage: usage.data,
        avg: avg.data,
      });

      const formatted = all.data.map((item, index) => ({
        id: index + 1,
        ...item,
      }));

      setTableData(formatted);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <Box
      sx={{
        display: "flex",
        gap: 5,
        flexDirection: {
          xs: "column",
          sm: "row",
        },
      }}
    >
      <Box>
        <Typography variant="h4" align="center" mt={2} mb={3}>
          Subscription Dashboard
        </Typography>

        <FilterBar filters={filters} setFilters={setFilters} />

        <Grid container spacing={3} mt={2}>
          <Grid item xs={12} md={4}>
            <StatsCard title="Total Cost" value={`₹ ${data.cost}`} />
          </Grid>
          <Grid item xs={12} md={4}>
            <StatsCard title="Total Usage" value={data.usage} />
          </Grid>
          <Grid item xs={12} md={4}>
            <StatsCard title="Average Value" value={`₹ ${data.avg}`} />
          </Grid>
        </Grid>

        <Box mt={5}>
          <Paper elevation={3} sx={{ p: 2 }}>
            <Charts data={data} />
          </Paper>
        </Box>
      </Box>

      <Box
        sx={{ display: "flex", justifyContent: "center", alignItems: "center" }}
      >
        <Box mt={5}>
          <Paper elevation={3} sx={{ p: 2 }}>
            <DataTable rows={tableData} />
          </Paper>
        </Box>
      </Box>
    </Box>
  );
}

export default Dashboard;
