import { useState } from "react";
import api from "../api/api";
import { useNavigate } from "react-router-dom";

function Register() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    fullName: "",
    email: "",
    phone: "",
    age: "",
    employmentType: "SALARIED",
    monthlyIncome: "",
    existingEmis: "",
    city: "",
    creditScore: "",
    password: "",
  });

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value,
    });
  };

  const handleRegister = async () => {
    try {
      await api.post("/api/auth/register", form);
      alert("Registration successful");
      navigate("/login");
    } catch (err) {
      alert("Registration failed");
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center relative overflow-hidden">

      {/* 🔥 Background Glow */}
      <div className="absolute w-[700px] h-[700px] bg-blue-500 opacity-20 blur-3xl rounded-full top-[-200px] left-[-200px]" />
      <div className="absolute w-[600px] h-[600px] bg-purple-500 opacity-20 blur-3xl rounded-full bottom-[-100px] right-[-100px]" />

      {/* 🧊 Glass Card */}
      <div className="glass w-[500px] p-8 rounded-xl z-10">

        <h2 className="text-2xl font-bold mb-6 text-center">
          Create Account
        </h2>

        <div className="grid grid-cols-2 gap-3">

          <input className="input-dark" name="fullName" placeholder="Full Name" onChange={handleChange} />
          <input className="input-dark" name="email" placeholder="Email" onChange={handleChange} />

          <input className="input-dark" name="phone" placeholder="Phone" onChange={handleChange} />
          <input className="input-dark" name="age" placeholder="Age" onChange={handleChange} />

          <select className="input-dark col-span-2" name="employmentType" onChange={handleChange}>
            <option value="SALARIED">Salaried</option>
            <option value="SELF_EMPLOYED">Self Employed</option>
          </select>

          <input className="input-dark" name="monthlyIncome" placeholder="Income" onChange={handleChange} />
          <input className="input-dark" name="existingEmis" placeholder="EMIs" onChange={handleChange} />

          <input className="input-dark col-span-2" name="city" placeholder="City" onChange={handleChange} />

          <input className="input-dark" name="creditScore" placeholder="Credit Score" onChange={handleChange} />
          <input className="input-dark" name="password" placeholder="Password" onChange={handleChange} />

        </div>

        <button
          onClick={handleRegister}
          className="btn-primary w-full mt-5"
        >
          Register
        </button>

        <p className="text-center text-gray-400 mt-4 text-sm">
          Already have an account?{" "}
          <span
            className="text-blue-400 cursor-pointer"
            onClick={() => navigate("/login")}
          >
            Login
          </span>
        </p>

      </div>
    </div>
  );
}

export default Register;