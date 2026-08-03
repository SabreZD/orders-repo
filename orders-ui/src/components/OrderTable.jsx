function OrderTable({ orders, onUpdate, onDelete}) {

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

                    <th>Update</th>
                    <th>Delete</th>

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

                        <td>

                           <button onClick={() => onUpdate(order)}>
                               Update
                           </button>
                        </td>
                        <td>
                            <button onClick={() => {
                                if (window.confirm(
                                    "Are you sure you want to delete this order?"
                                  )) {
                                      onDelete(order.orderId);
                                     }
                                 }}>
                                Delete
                            </button>
                         </td>

                    </tr>
                ))}
            </tbody>
        </table>
    );
}

export default OrderTable;