import { useLocation } from "react-router-dom";
import LoanCard from "../components/LoanCard";

function Recommendations() {

  const location = useLocation();
  const data = location.state || [];

  if (!data || data.length === 0) {
    return (
      <div className="min-h-screen flex items-center justify-center text-gray-400">
        No recommendations found
      </div>
    );
  }

  return (
    <div className="min-h-screen px-10 py-10">

      <h2 className="text-3xl font-bold text-center mb-10">
        Recommended Loans
      </h2>

      <div className="flex flex-wrap justify-center gap-6">
        {data.map((loan, i) => (
          <LoanCard key={i} loan={loan} />
        ))}
      </div>

    </div>
  );
}

export default Recommendations;