const ORDER_API_URL = "http://localhost:8082/api/order";


export async function getOrders() {

    const response = await fetch(ORDER_API_URL);

    if (!response.ok) {
        throw new Error("Failed to fetch orders");
    }

    return await response.json();
}


export async function createOrder(order) {

    const response = await fetch(ORDER_API_URL, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(order)

    });

    if (!response.ok) {
        throw new Error("Failed to create order");
    }

    return await response.json();
}