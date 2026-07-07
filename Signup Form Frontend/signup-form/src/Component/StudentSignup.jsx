import { useState } from "react";
import axios from "axios";


export const StudentSignup=()=> {

    const [student, setStudent] = useState({
        id: "",
        name: "",
        marks: "",
        gender: ""
    });

    const handleChange = (e) => {

        setStudent({
            ...student,
            [e.target.name]: e.target.value
        });

    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        const data = {
            id: Number(student.id),
            name: student.name,
            marks: Number(student.marks),
            gender: student.gender
        };

        console.log(data);

        try {

            const response = await axios.post(
                "http://localhost:8080/students",
                data
            );

            console.log(response.data);

            alert("Student Registered Successfully");

            setStudent({
                id: "",
                name: "",
                marks: "",
                gender: ""
            });

        } catch (error) {

            console.log(error.response);

        }

    };

    return (

        <div className="container">

            <h2>Student Signup Form</h2>

            <form onSubmit={handleSubmit}>

                <div className="form-group">

                    <label>Student ID</label>

                    <input
                        type="number"
                        name="id"
                        placeholder="Enter Student ID"
                        value={student.id}
                        onChange={handleChange}
                        required
                    />

                </div>

                <div className="form-group">

                    <label>Name</label>

                    <input
                        type="text"
                        name="name"
                        placeholder="Enter Name"
                        value={student.name}
                        onChange={handleChange}
                        required
                    />

                </div>

                <div className="form-group">

                    <label>Marks</label>

                    <input
                        type="number"
                        name="marks"
                        placeholder="Enter Marks"
                        value={student.marks}
                        onChange={handleChange}
                        required
                    />

                </div>

                <div className="form-group">

                    <label>Gender</label>

                    <select
                        name="gender"
                        value={student.gender}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Select Gender</option>
                        <option value="MALE">MALE</option>
                        <option value="FEMALE">FEMALE</option>
                        <option value="OTHER">OTHER</option>
                    </select>

                </div>

                <button type="submit">
                    Register
                </button>

            </form>

        </div>

    );

}

