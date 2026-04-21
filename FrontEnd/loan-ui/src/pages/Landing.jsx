import { useNavigate } from "react-router-dom";

function Landing() {
  const navigate = useNavigate();

  return (
    <div className="h-screen flex flex-col justify-center items-center relative overflow-hidden">

      {/* 🔥 Background Gradient */}
      <div className="absolute w-[800px] h-[800px] bg-blue-500 opacity-20 blur-3xl rounded-full top-[-200px] left-[-200px]" />
      <div className="absolute w-[600px] h-[600px] bg-purple-500 opacity-20 blur-3xl rounded-full bottom-[-100px] right-[-100px]" />

      {/* 🧠 Content */}
      <div className="text-center z-10">

        <h1 className="text-6xl font-bold mb-6 leading-tight">
          Smart Loan
          <span className="block bg-gradient-to-r from-blue-400 to-cyan-400 bg-clip-text text-transparent">
            Recommendation Engine
          </span>
        </h1>

        <p className="text-gray-400 text-lg mb-10">
          AI-powered loan matching tailored to your financial profile
        </p>

        <div className="space-x-6">
          <button
            onClick={() => navigate("/login")}
            className="btn-primary"
          >
            Get Started
          </button>

          <button
            onClick={() => navigate("/register")}
            className="px-6 py-2 border border-gray-600 rounded-lg hover:bg-gray-800 transition"
          >
            Create Account
          </button>
        </div>
      </div>
    </div>
  );
}

export default Landing;