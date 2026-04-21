function LoanCard({ loan }) {
  return (
    <div className="glass p-5 rounded-xl w-[280px] hover:scale-105 transition">

      <h3 className="text-lg font-bold mb-2">{loan.loanName}</h3>

      <p className="text-gray-400">Interest: {loan.interestRate}%</p>
      <p className="text-gray-400">EMI: ₹{loan.emi}</p>

      <p className="mt-3 font-semibold text-blue-400">
        Score: {loan.score.toFixed(2)}
      </p>

      <div className="mt-3">
        <span
          className={`px-3 py-1 rounded text-sm ${
            loan.eligible
              ? "bg-green-500/20 text-green-400"
              : "bg-red-500/20 text-red-400"
          }`}
        >
          {loan.eligible ? "Eligible" : "Not Eligible"}
        </span>
      </div>
    </div>
  );
}

export default LoanCard;