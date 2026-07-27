const CUSTOMER_API_URL = "http://localhost:8082/api/customer";

export async function createCustomer(customer) {

//    const response = await fetch(CUSTOMER_API_URL, {
//
//        method: "POST",
//
//        headers: {
//            "Content-Type": "application/json"
//        },
//
//        body: JSON.stringify(customer)
//
//    });
//
//    if (!response.ok) {
//        throw new Error("Failed to create customer");
//    }
//
//    return await response.json();

    const response = await axios.post(
        CUSTOMER_API_URL,
        customer
    );

    return response.data;
}