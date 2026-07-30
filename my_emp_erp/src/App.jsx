import { useEffect, useState } from "react";
import axios from "axios";
import "./App.css";

const API_URL = "http://localhost:8080/api/employees";
const IMAGE_URL = "http://localhost:8080/images";

function App(){
  const [employees, setEmployees] = useState([]);
  const[formData, setFormData] = useState({
    name: "",
    email: "",
    mobile: "",
    address: "",
  });
  const [image,setImage] = useState(null);    // imsge is objective data that is why we use null
  const loadEmployees = async () => {          // async: asynchronous functn is used to serialize the data...
                                                // ... cause multiple data is coming from the backend
  try{
        const response = await axios.get(API_URL);
        setEmployees(response.data)

  }catch(error){
    console.error( error)
    alert("ECan't connect to spring boot")
  }

};
useEffect(() => {
  loadEmployees();
}, []);

const handleChange = (event) => {
  setFormData({
    ...formData,
    [event.target.name]: event.target.value,
  });
};
const handleSubmit = async (event) => {
  event.preventDefault();
  const employeeData = new FormData();
  employeeData.append("name", formData.name);
  employeeData.append("email", formData.email);
  employeeData.append("mobile", formData.mobile);
  employeeData.append("address", formData.address);
  if(image){
    employeeData.append("image", image);

  }
  try{
    await axios.post(API_URL, employeeData);
    alert("Employee added successfully");
    setFormData({
      name: "",
      email: "",
      mobile: "",
      address: "",
    });
    setImage(null);
    document.getElementById("image").value = "";
    loadEmployees();

  }catch(error){
    console.error(error);
    alert("Error could not be added");
  }
};

const deleteEmployee = async (id) => {
  const confirmed = window.confirm("Do you want to delete emp record?");
  if(!confirmed){
    return;
  }
  try{

      await axios.delete(`${API_URL}/${id}`);
      loadEmployees();

  } catch(error){
    console.error(error);
    alert("Employee could not be deleted");
  }
};

// html work
return(
  <div className="container">
  <h1> EMPLOYEEProfile</h1>
  <form onSubmit={handleSubmit}>
  <input 
      type="text" 
      name="name"
      placeholder=" Enter Name"
      value={formData.name}
      onChange={handleChange}
      required/>

      <input
      type="email" 
      name="email"
      placeholder=" Enter Email"
      value={formData.email}
      onChange={handleChange}
      required/>

      <input
      type="text" 
      name="mobile"
      placeholder=" Enter Mobile"
      value={formData.mobile}
      onChange={handleChange}
      required/>

      <input
      type="text" 
      name="address"
      placeholder=" Enter Address"
      value={formData.address}
      onChange={handleChange}
      required/>

      <input 
      id="image"
      type="file"
      accept="image/*"
      onChange={(e) => setImage(e.target.files[0])}
      />
      <button type="submit">Add Employee</button>
      </form>

      <h2>EMPLOYEE RECORDS</h2>
      {employees.length === 0 ? (
        <p className="empty-message">No EMPLOYEE record Available</p>
      ) : (
        <div className="employee-list">
        {
          employees.map((employee) => (
            <div key={employee.id} className="employee-card">
              <img 
              src={`${IMAGE_URL}/${employee.image}`}
              alt={employee.name} 
              />
              <h3>{employee.name}</h3>
              <p>
                <strong>Email:</strong> {employee.email}
              </p>
              <p>
                <strong>Address:</strong> {employee.address}
              </p>
              <p>
                <strong>Mobile:</strong> {employee.mobile}
              </p>
              <button className="delete-buttone" onClick={() => deleteEmployee(employee.id)}>
                Delete
              </button>
            </div>
          ))}
      </div>
    )}
  </div>
);
}

export default App;