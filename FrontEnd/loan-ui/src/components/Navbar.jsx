import { useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");

  return (
    <div className="flex justify-between items-center px-10 py-5 bg-transparent absolute w-full z-10">

      <h1
        className="text-2xl font-bold bg-gradient-to-r from-blue-400 to-cyan-400 bg-clip-text text-transparent cursor-pointer"
        onClick={() => navigate("/")}
      >
        LoanAI
      </h1>

      <div className="space-x-6">
        {!token ? (
          <>
            <button onClick={() => navigate("/login")} className="hover:text-blue-400">
              Login
            </button>

            <button
              onClick={() => navigate("/register")}
              className="btn-primary"
            >
              Register
            </button>
          </>
        ) : (
          <button
            onClick={() => {
              localStorage.removeItem("token");
              navigate("/");
            }}
            className="text-red-400"
          >
            Logout
          </button>
        )}
      </div>
    </div>
  );
}

export default Navbar;