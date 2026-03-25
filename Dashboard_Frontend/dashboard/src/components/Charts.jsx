import React from "react";
import { BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer } from "recharts";

function Charts({ data }) {
  const chartData = [
    { name: "Cost", value: data.cost },
    { name: "Usage", value: data.usage },
    { name: "Avg", value: data.avg }
  ];

  return (
    <>
      <h2 style={{ textAlign: "center" }}>Analytics</h2>

      <ResponsiveContainer width="100%" height={300}>
        <BarChart data={chartData}>
          <XAxis dataKey="name" />
          <YAxis />
          <Tooltip />
          <Bar dataKey="value" />
        </BarChart>
      </ResponsiveContainer>
    </>
  );
}

export default Charts;