import { useState } from "react";
import OrdersPage from "./pages/OrdersPage";
import CreateOrderPage from "./pages/CreateOrderPage";
import axios from "axios";

function App() {

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [isLoggedIn, setIsLoggedIn] = useState(false);

    const [showOrders, setShowOrders] = useState(false);

    const login = async () => {

        try {

            const response = await axios.post(
                "http://localhost:8082/api/auth/login",
                {
                    username: username,
                    password: password
                }
            );

               console.log("Login successful");
               console.log(response.data);
               setIsLoggedIn(true);

        } catch (error) {
            console.error("Login failed:", error);
            if (error.response) {
                console.log("Status:", error.response.status);
                console.log("Data:", error.response.data);

                alert("Invalid username or password");
            } else {
                alert("Could not connect to the server");

          }
        }
    };

    if (!isLoggedIn) {

        return (
            <div>

                <h1>Login</h1>

                <input
                    type="text"
                    placeholder="Username"
                    value={username}
                    onChange={(e) => setUsername(e.target.value)}
                />

                <br />
                <br />

                <input
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                />

                <br />
                <br />

                <button onClick={login}>
                    Login
                </button>

            </div>
        );
    }

    return (

        <div>

            <h1>Order Management System</h1>

            {!showOrders && <CreateOrderPage />}

            <button onClick={() => setShowOrders(!showOrders)}>
                {showOrders ? "Hide Orders" : "View Orders"}
            </button>

            {showOrders && <OrdersPage />}

        </div>

    );
}

export default App;