    import {useState} from "react"
    import OrdersPage from "./pages/OrdersPage";
    import CreateOrderPage from "./pages/CreateOrderPage";

    function App() {
        const [showOrders, setShowOrders] = useState(false); // boolean showOrders = false;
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