import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/api";

function Dashboard() {
  const [amount, setAmount] = useState("");
  const [tenure, setTenure] = useState("");

  const navigate = useNavigate();

  const getRecommendations = async () => {
    try {
      const token = localStorage.getItem("token");

      const res = await api.get(
        `/api/recommendations?userId=1&amount=${amount}&tenure=${tenure}`,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      navigate("/recommendations", { state: res.data });

    } catch (err) {
      alert("Error fetching recommendations");
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center relative overflow-hidden">

      {/* 🔥 Background Glow */}
      <div className="absolute w-[700px] h-[700px] bg-blue-500 opacity-20 blur-3xl rounded-full top-[-200px] left-[-200px]" />
      <div className="absolute w-[600px] h-[600px] bg-purple-500 opacity-20 blur-3xl rounded-full bottom-[-100px] right-[-100px]" />

      {/* 🧊 Glass Card */}
      <div className="glass w-[420px] p-8 rounded-xl z-10">

        <h2 className="text-2xl font-bold mb-6 text-center">
          Loan Calculator
        </h2>

        <input
          className="input-dark"
          placeholder="Loan Amount (₹)"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
        />

        <input
          className="input-dark"
          placeholder="Tenure (months)"
          value={tenure}
          onChange={(e) => setTenure(e.target.value)}
        />

        <button
          onClick={getRecommendations}
          className="btn-primary w-full mt-5"
        >
          Get Recommendations
        </button>

      </div>
    </div>
  );
}

export default Dashboard;