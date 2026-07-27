import { useEffect, useState } from "react";
import { getOrders } from "../services/OrderService";
import OrderTable from "../components/OrderTable";

function OrdersPage() {

    const [orders, setOrders] = useState([]); // List<Order> orders = []

    useEffect(() => {

        getOrders()
            .then(data => {

                setOrders(data);

            })
            .catch(error => {

                console.error(error);

            });

    }, []);

    return (

        <div>

            <h2>Orders</h2>

            <OrderTable
                orders={orders}
            />

        </div>

    );

}

export default OrdersPage;