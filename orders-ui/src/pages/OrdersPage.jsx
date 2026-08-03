
import { useEffect, useState } from "react";
import {
    getOrders,
    updateOrder,
    deleteOrder
} from "../services/OrderService";

import OrderTable from "../components/OrderTable";
import UpdateOrderForm from "../components/UpdateOrderForm";


function OrdersPage() {

    // List of orders
    const [orders, setOrders] = useState([]); // List orders = new ArrayList();

    // The order currently being edited
    const [selectedOrder, setSelectedOrder] = useState(null);


    // Load orders when the page is displayed
    useEffect(() => {

        loadOrders();

    }, []);


    // Get all orders from the backend
    async function loadOrders() {

        try {

            const data = await getOrders();

            setOrders(data);

        } catch (error) {

            console.error(
                "Failed to load orders:",
                error
            );

        }

    }


    // Called when the user clicks
    // the Update button in OrderTable
    function handleEdit(order) {

        // Store the selected order
        // This will display UpdateOrderForm
        setSelectedOrder(order);

    }


    // Called when the user submits
    // the UpdateOrderForm
    async function handleUpdate(updatedOrder) {

        try {

            console.log(
                "Sending updated order:",
                updatedOrder
            );


            // Call PUT /api/order
            const updated =
                await updateOrder(updatedOrder);


            // Update the order in the local list, lambda
            setOrders(previousOrders =>

                previousOrders.map(order =>

                    order.orderId === updated.orderId
                        ? updated
                        : order

                )

            );


            // Close the update form
            setSelectedOrder(null);


            console.log(
                "Order updated successfully"
            );


        } catch (error) {

            console.error(
                "Failed to update order:",
                error
            );

        }

    }


    // Called when the user clicks Delete
    async function handleDelete(orderId) {

        try {

            // Call DELETE /api/order/{id}
            await deleteOrder(orderId);


            // Remove the deleted order
            // from the local list
            setOrders(previousOrders =>

                previousOrders.filter(
                    order =>
                        order.orderId !== orderId
                )

            );


            // If the deleted order was
            // currently being edited,
            // close the update form
            if (
                selectedOrder &&
                selectedOrder.orderId === orderId
            ) {

                setSelectedOrder(null);

            }


            console.log(
                "Order deleted successfully"
            );


        } catch (error) {

            console.error(
                "Failed to delete order:",
                error
            );

        }

    }


    // Called when the user clicks
    // Cancel on UpdateOrderForm
    function handleCancelUpdate() {

        // Close the update form
        // without changing the order
        setSelectedOrder(null);

    }


    return (

        <div>

            <h2>Orders</h2>


            {/*
                Display UpdateOrderForm only
                when an order has been selected
            */}

            {selectedOrder && (

                <UpdateOrderForm

                    order={selectedOrder}

                    onUpdate={handleUpdate}

                    onCancel={handleCancelUpdate}

                />

            )}


            {/*
                Display the list of orders
            */}

            <OrderTable

                orders={orders}

                onUpdate={handleEdit}

                onDelete={handleDelete}

            />

        </div>

    );

}


export default OrdersPage;

