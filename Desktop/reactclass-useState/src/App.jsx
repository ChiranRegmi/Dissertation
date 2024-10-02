import { useState } from "react"

function App() {

  const [counter, setCounter] = useState(1)
  function decrease() {
    setCounter(counter - 1);
    if (counter == 0)
      setCounter(counter);


  }
}

function increase() {
  setCounter(counter + 1);
  if (counter == 10)
    setCounter(counter);


}

function reset() {
  setCounter(0);
}


return (
  <div className="h-screen bg-slate-100 w-full flex items-center justify-center">
    <div className="max-w-3xl flex gap-3 items-center justify-center w-full p-6 rounded-xl bg-gray-200 shadow border border-gray-200">

      {/* Increase Button */}
      <button onClick={() => decrease()} className=" px-4 py-2 bg-red-500 text-white rounded-lg">Decrease</button>
      <span className="inline-block px-4 py-2 bg-white rounded-lg font-semibold">
        {counter}
      </span>

      {/* Increase Button */}
      <button onClick={() => increase()} className="px-4 py-2 bg-green-500 text-white rounded-lg" disabled={false}>Increase</button>

      <button onClick={() => reset()} className=" px-4 py-2 bg-orange-500 text-white rounded-lg">Reset</button>

    </div>
  </div >

)


export default App