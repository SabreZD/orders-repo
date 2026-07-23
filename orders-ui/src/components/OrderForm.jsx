import { useState } from "react";
import { createCustomer } from "../services/CustomerService";
import { createOrder } from "../services/OrderService";

function OrderForm() {

    // Customer state
    const [firstName, setFirstName] = useState("");
    const [lastName, setLastName] = useState("");
    const [email, setEmail] = useState("");
    const [mobileNumber, setMobileNumber] = useState("");

    // Order state
    const [type, setType] = useState("instore");

    // In-store fields
    const [immediatePayment, setImmediatePayment] = useState("");
    const [cashierName, setCashierName] = useState("");

    // Online fields
    const [deliveryAddress, setDeliveryAddress] = useState("");
    const [shippingCode, setShippingCode] = useState("");

    // UI state
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);


    async function handleSubmit(event) {

        event.preventDefault();

        setMessage("");
        setError("");
        setLoading(true);

        try {

            // =========================================
            // STEP 1: CREATE CUSTOMER
            // =========================================

            const customerData = {

                name: {
                    firstName: firstName,
                    lastName: lastName
                },

                email: email,

                mobileNumber: mobileNumber

            };
             console.log(
                        "STEP 1 - Customer data:",
                        customerData
                    );

            const customer = await createCustomer(customerData);

            console.log(
                        "STEP 1 SUCCESS - Customer response:",
                        customer
                    );
            // =========================================
            // STEP 2: GET CUSTOMER ID
            // =========================================

            const customerId = customer.id;

            console.log("Created Customer ID:", customerId);


            // =========================================
            // STEP 3: CREATE ORDER
            // =========================================

            let orderData;


            // INSTORE ORDER

            if (type === "instore") {

                orderData = {

                    type: "instore",

                    immediatePayment:
                        Number(immediatePayment),

                    cashierName:
                        cashierName,

                    customerId:
                        customerId

                };

            }

            // ONLINE ORDER

            else {

                orderData = {

                    type: "online",

                    deliveryAddress:
                        deliveryAddress,

                    shippingCode:
                        shippingCode,

                    customerId:
                        customerId

                };

            }


            console.log(
                "Creating Order:",
                orderData
            );


            const order =
                await createOrder(orderData);


            // =========================================
            // STEP 4: SUCCESS
            // =========================================

            setMessage(
                `Order created successfully. ` +
                `Customer ID: ${customerId}`
            );

            console.log(
                "Created Order:",
                order
            );


        } catch (error) {

            console.error("ERROR CREATING CUSTOMER OR ORDER:",error);

            setError(
                error.message
            );

        } finally {

            setLoading(false);

        }

    }


    return (

        <div>

            <h2>Create New Order</h2>


            <form onSubmit={handleSubmit}>


                {/* ================================= */}
                {/* CUSTOMER INFORMATION */}
                {/* ================================= */}

                <h3>Customer Information</h3>


                <div>

                    <label>
                        First Name
                    </label>

                    <br />

                    <input
                        type="text"
                        value={firstName}
                        onChange={
                            e =>
                                setFirstName(
                                    e.target.value
                                )
                        }
                        required
                    />

                </div>


                <br />


                <div>

                    <label>
                        Last Name
                    </label>

                    <br />

                    <input
                        type="text"
                        value={lastName}
                        onChange={
                            e =>
                                setLastName(
                                    e.target.value
                                )
                        }
                        required
                    />

                </div>


                <br />


                <div>

                    <label>
                        Email
                    </label>

                    <br />

                    <input
                        type="email"
                        value={email}
                        onChange={
                            e =>
                                setEmail(
                                    e.target.value
                                )
                        }
                        required
                    />

                </div>


                <br />


                <div>

                    <label>
                        Mobile Number
                    </label>

                    <br />

                    <input
                        type="text"
                        value={mobileNumber}
                        onChange={
                            e =>
                                setMobileNumber(
                                    e.target.value
                                )
                        }
                        required
                    />

                </div>


                {/* ================================= */}
                {/* ORDER TYPE */}
                {/* ================================= */}

                <h3>Order Information</h3>


                <div>

                    <label>
                        Order Type
                    </label>

                    <br />

                    <select
                        value={type}
                        onChange={
                            e =>
                                setType(
                                    e.target.value
                                )
                        }
                    >

                        <option value="instore">
                            In-store
                        </option>

                        <option value="online">
                            Online
                        </option>

                    </select>

                </div>


                <br />


                {/* ================================= */}
                {/* INSTORE ORDER */}
                {/* ================================= */}

                {type === "instore" && (

                    <div>

                        <h3>
                            In-store Order Details
                        </h3>


                        <div>

                            <label>
                                Immediate Payment
                            </label>

                            <br />

                            <input
                                type="number"
                                value={
                                    immediatePayment
                                }
                                onChange={
                                    e =>
                                        setImmediatePayment(
                                            e.target.value
                                        )
                                }
                                required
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
                                value={
                                    cashierName
                                }
                                onChange={
                                    e =>
                                        setCashierName(
                                            e.target.value
                                        )
                                }
                                required
                            />

                        </div>

                    </div>

                )}


                {/* ================================= */}
                {/* ONLINE ORDER */}
                {/* ================================= */}

                {type === "online" && (

                    <div>

                        <h3>
                            Online Order Details
                        </h3>


                        <div>

                            <label>
                                Delivery Address
                            </label>

                            <br />

                            <input
                                type="text"
                                value={
                                    deliveryAddress
                                }
                                onChange={
                                    e =>
                                        setDeliveryAddress(
                                            e.target.value
                                        )
                                }
                                required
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
                                value={
                                    shippingCode
                                }
                                onChange={
                                    e =>
                                        setShippingCode(
                                            e.target.value
                                        )
                                }
                                required
                            />

                        </div>

                    </div>

                )}


                <br />


                {/* ================================= */}
                {/* SUBMIT */}
                {/* ================================= */}

                <button
                    type="submit"
                    disabled={loading}
                >

                    {loading
                        ? "Creating Order..."
                        : "Create Order"
                    }

                </button>


            </form>


            {/* ================================= */}
            {/* SUCCESS MESSAGE */}
            {/* ================================= */}

            {message && (

                <p>
                    {message}
                </p>

            )}


            {/* ================================= */}
            {/* ERROR MESSAGE */}
            {/* ================================= */}

            {error && (

                <p>
                    {error}
                </p>

            )}

        </div>

    );

}

export default OrderForm;