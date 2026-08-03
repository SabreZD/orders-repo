import { useState } from "react";

function UpdateOrderForm({ order, onUpdate, onCancel }) {

    const [status, setStatus] = useState(
        order.status || ""
    );

    const [deliveryAddress, setDeliveryAddress] = useState(
        order.deliveryAddress || ""
    );

    const [shippingCode, setShippingCode] = useState(
        order.shippingCode || ""
    );

    const [cashierName, setCashierName] = useState(
        order.cashierName || ""
    );

    const [immediatePayment, setImmediatePayment] = useState(
        order.immediatePayment || 0
    );


    function handleSubmit(event) {

        event.preventDefault();


        // Determine the order type
        // If delivery address OR shipping code has a value,
        // the order is considered an online order.
        const type =
            deliveryAddress.trim() !== "" ||
            shippingCode.trim() !== ""
                ? "online"
                : "instore";


        const updatedOrder = {

            ...order,

            // Required by Jackson to determine
            // which concrete Order class to create
            type: type,

            status: status,

            deliveryAddress:
                deliveryAddress,

            shippingCode:
                shippingCode,

            cashierName:
                cashierName,

            immediatePayment:
                Number(immediatePayment)

        };


        console.log(
            "Sending updated order:",
            updatedOrder
        );


        onUpdate(updatedOrder);

    }


    return (

        <div>

            <h3>Update Order</h3>

            <form onSubmit={handleSubmit}>

                <p>
                    Order ID: {order.orderId}
                </p>


                <div>

                    <label>
                        Status
                    </label>

                    <br />

                    <input
                        type="text"
                        value={status}
                        onChange={
                            e =>
                                setStatus(
                                    e.target.value
                                )
                        }
                    />

                </div>


                <br />


                <div>

                    <label>
                        Delivery Address
                    </label>

                    <br />

                    <input
                        type="text"
                        value={deliveryAddress}
                        onChange={
                            e =>
                                setDeliveryAddress(
                                    e.target.value
                                )
                        }
                    />

                </div>


                <br />


                <div>

                    <label>
                        Shipping Code
                    </label>

                    <br />

                    <input
                        type="text"
                        value={shippingCode}
                        onChange={
                            e =>
                                setShippingCode(
                                    e.target.value
                                )
                        }
                    />

                </div>


                <br />


                <div>

                    <label>
                        Cashier Name
                    </label>

                    <br />

                    <input
                        type="text"
                        value={cashierName}
                        onChange={
                            e =>
                                setCashierName(
                                    e.target.value
                                )
                        }
                    />

                </div>


                <br />


                <div>

                    <label>
                        Immediate Payment
                    </label>

                    <br />

                    <input
                        type="number"
                        value={immediatePayment}
                        onChange={
                            e =>
                                setImmediatePayment(
                                    e.target.value
                                )
                        }
                    />

                </div>


                <br />


                <button type="submit">
                    Update Order
                </button>


                <button
                    type="button"
                    onClick={onCancel}
                >
                    Cancel
                </button>

            </form>

        </div>

    );

}

export default UpdateOrderForm;

