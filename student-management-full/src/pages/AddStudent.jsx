import { useState } from "react";
import api from "../api";

function AddStudent() {

  const [student, setStudent] = useState({
    id:"",
    name:"",
    email:"",
    marks:"",
    phn:"",
    course:""
  });

  const [msg, setMsg] = useState("");

  const handleChange = (e) => {
    setStudent({
      ...student,
      [e.target.name]:e.target.value
    });
  };

  const submitData = async (e) => {

    e.preventDefault();

    await api.post("/set", student);

    setMsg("Student Added Successfully");

    setStudent({
      id:"",
      name:"",
      email:"",
      marks:"",
      phn:"",
      course:""
    });
  };

  return (

    <div className="container">

      <h1>Add Student</h1>

      <form onSubmit={submitData} className="form">


        <input
          type="text"
          name="name"
          placeholder="Enter Name"
          value={student.name}
          onChange={handleChange}
        />

        <input
          type="email"
          name="email"
          placeholder="Enter Email"
          value={student.email}
          onChange={handleChange}
        />

        <input
          type="number"
          name="marks"
          placeholder="Enter Marks"
          value={student.marks}
          onChange={handleChange}
        />

        <input
          type="text"
          name="phn"
          placeholder="Enter Phone Number"
          value={student.phn}
          onChange={handleChange}
        />

        <input
          type="text"
          name="course"
          placeholder="Enter Course"
          value={student.course}
          onChange={handleChange}
        />

        <button type="submit">
          Submit
        </button>

        {
          msg && (
            <h3
              style={{
                color:"green",
                textAlign:"center"
              }}
            >
              {msg}
            </h3>
          )
        }

      </form>

    </div>
  );
}

export default AddStudent;