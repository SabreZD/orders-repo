function OrderTable({ orders }) {

    return (
        <table border="1">
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Status</th>
                    <th>Customer</th>
                    <th>Email</th>
                    <th>Mobile</th>
                    <th>Delivery</th>
                    <th>Shipping</th>
                    <th>Cashier</th>
                    <th>Payment</th>
                    <th>Date</th>
                </tr>
            </thead>

            <tbody>
                {orders.map(order => (
                    <tr key={order.orderId}>

                        <td>{order.orderId}</td>

                        <td>{order.status}</td>

                        <td>
                            {order.customer.name.firstName}{" "}
                            {order.customer.name.lastName}
                        </td>

                        <td>
                            {order.customer.email}
                        </td>

                        <td>
                            {order.customer.mobileNumber}
                        </td>

                        <td>
                            {order.deliveryAddress || "N/A"}
                        </td>

                        <td>
                            {order.shippingCode || "N/A"}
                        </td>

                        <td>
                            {order.cashierName || "N/A"}
                        </td>

                        <td>
                            {order.immediatePayment ?? 0}
                        </td>

                        <td>
                            {new Date(order.date).toLocaleString()}
                        </td>

                    </tr>
                ))}
            </tbody>
        </table>
    );
}

export default OrderTable;