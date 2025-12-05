import { useState } from "react";
import SumaController from "./module/suma.controller";
function App(){
  const [nums, setNums] = useState({
  num1: 0,
  num2: 0
});

const[suma, setSuma] = useState(0);

const handleChange = e => {
  setNums(previus => {
    return {
      ...previus,
      [name]: value
    }
})
};

const dosuma= async () => {
  setSuma(await SumaController.dosuma(nums));
}


  return(
    <>
    <nav class="navbar bg-body-tertiary">
      <div class="container-fluid">
        <a class="navbar-brand" href="#">cris</a>
      </div>
    </nav>

    <div class="container mt-4">
      <h2>suma de numeros</h2>
      <hr />
      <div className="row">
        <div className="col-4">
          <input type="text" onChange={(e)=> handleChange(e)} className="form-control" />
        </div>
        <div className="col-4">
          <input type="text" onChange={(e)=> handleChange(e)} className="form-control" />
          </div>
        <div className="col-4">
          <button className="btn btn-primary">sumar</button>
        </div>
      </div>
      <br />
      <h3>resultado: {suma}</h3>
    </div>
    </>
  )
}

export default App;