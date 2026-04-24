async function fetchData(url) {
  const response = await fetch(url);
  if (!response.ok) return [];
  return response.json();
}

function renderChart(id, type, labels, values, label) {
  const el = document.getElementById(id);
  if (!el) return;
  new Chart(el, {
    type,
    data: {
      labels,
      datasets: [{
        label,
        data: values,
        backgroundColor: ["#ef4444", "#f87171", "#fb7185", "#fecaca", "#fca5a5", "#dc2626"],
        borderColor: "#d90429",
        borderWidth: 1
      }]
    },
    options: { responsive: true, maintainAspectRatio: false }
  });
}

async function loadCharts() {
  const monthly = await fetchData("/api/chart/monthly");
  if (Array.isArray(monthly) && document.getElementById("monthlyChart")) {
    renderChart("monthlyChart", "line", monthly.map(m => `M${m[0]}`), monthly.map(m => m[1]), "Monthly Donations");
  }

  const category = await fetchData("/api/chart/category");
  if (Array.isArray(category) && document.getElementById("categoryChart")) {
    renderChart("categoryChart", "pie", category.map(c => c[0]), category.map(c => c[1]), "Food Category");
  }

}

document.addEventListener("DOMContentLoaded", loadCharts);
