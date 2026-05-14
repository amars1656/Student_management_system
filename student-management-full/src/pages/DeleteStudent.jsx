import { useState } from "react";
import api from "../api";

function DeleteStudent() {

  const [id, setId] = useState("");
  const [msg, setMsg] = useState("");

  const deleteStudent = async () => {

    await api.delete(`/${id}/delete`);

    setMsg("Student Deleted Successfully");

    setId("");
  };

  return (

    <div className="container">

      <h1>Delete Student</h1>

      <div
        style={{
          display:"flex",
          flexDirection:"column",
          alignItems:"center",
          justifyContent:"center",
          gap:"15px",
          marginTop:"20px"
        }}
      >

        <input
          type="number"
          placeholder="Enter Student Id"
          value={id}
          onChange={(e)=>setId(e.target.value)}
          style={{width:"300px"}}
        />

        <button
          onClick={deleteStudent}
          style={{width:"320px"}}
        >
          Delete Student
        </button>

        {
          msg && (
            <h3 style={{color:"green"}}>
              {msg}
            </h3>
          )
        }

      </div>

    </div>
  );
}

export default DeleteStudent;