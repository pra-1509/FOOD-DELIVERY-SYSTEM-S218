import React, { useState } from 'react'
import './LoginPopup.css'
import { assets } from '../../assets/assets'

const LoginPopup = ({setShowLogin}) => {

    const [currState,setCurrState] = useState("Sign Up");
    const [data, setData] = useState({
        name: "",
        email: "",
        password: ""
    });
    const [isLoading, setIsLoading] = useState(false);
    const [error, setError] = useState("");

    const onChangeHandler = (event) => {
        const name = event.target.name;
        const value = event.target.value;
        setData(data => ({...data, [name]: value}));
    }

    const onLogin = async (event) => {
        event.preventDefault();
        setIsLoading(true);
        setError("");
        
        try {
            const response = await fetch('/api/login', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    email: data.email,
                    password: data.password
                })
            });

            const responseData = await response.json();
            
            if (response.ok) {
                // Store token or user data as needed
                localStorage.setItem('authToken', responseData.token);
                setShowLogin(false);
                // Reset form
                setData({name: "", email: "", password: ""});
            } else {
                setError(responseData.message || 'Login failed');
            }
        } catch (error) {
            setError('Network error. Please try again.');
        } finally {
            setIsLoading(false);
        }
    }

    const onSignup = async (event) => {
        event.preventDefault();
        setIsLoading(true);
        setError("");
        
        // Basic validation
        if (!data.name || !data.email || !data.password) {
            setError("All fields are required");
            setIsLoading(false);
            return;
        }

        if (data.password.length < 6) {
            setError("Password must be at least 6 characters");
            setIsLoading(false);
            return;
        }

        try {
            const response = await fetch('/api/signup', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    name: data.name,
                    email: data.email,
                    password: data.password
                })
            });

            const responseData = await response.json();
            
            if (response.ok) {
                // Store token or user data as needed
                localStorage.setItem('authToken', responseData.token);
                setShowLogin(false);
                // Reset form
                setData({name: "", email: "", password: ""});
                alert('Account created successfully!');
            } else {
                setError(responseData.message || 'Signup failed');
            }
        } catch (error) {
            setError('Network error. Please try again.');
        } finally {
            setIsLoading(false);
        }
    }

  return (
    <div className='login-popup'>
        <div className="login-popup-container">
            <div className="login-popup-title">
                <h2>{currState}</h2> <img onClick={()=>setShowLogin(false)} src={assets.cross_icon} alt="" />
            </div>
            <form onSubmit={currState === "Login" ? onLogin : onSignup}>
                <div className="login-popup-inputs">
                    {currState==="Sign Up"?<input 
                        type="text" 
                        name="name"
                        placeholder='Your name' 
                        value={data.name}
                        onChange={onChangeHandler}
                        required
                    />:<></>}
                    <input 
                        type="email" 
                        name="email"
                        placeholder='Your email' 
                        value={data.email}
                        onChange={onChangeHandler}
                        required
                    />
                    <input 
                        type="password" 
                        name="password"
                        placeholder='Password' 
                        value={data.password}
                        onChange={onChangeHandler}
                        required
                    />
                </div>
                {error && <p style={{color: 'red', fontSize: '12px', margin: '0'}}>{error}</p>}
                <button type="submit" disabled={isLoading}>
                    {isLoading ? "Loading..." : (currState==="Login"?"Login":"Create account")}
                </button>
            </form>
            <div className="login-popup-condition">
                <input type="checkbox" name="" id="" />
                <p>By continuing, i agree to the terms of use & privacy policy.</p>
            </div>
            {currState==="Login"
                ?<p>Create a new account? <span onClick={()=>setCurrState('Sign Up')}>Click here</span></p>
                :<p>Already have an account? <span onClick={()=>setCurrState('Login')}>Login here</span></p>
            }
        </div>
    </div>
  )
}

export default LoginPopup
