import axios from "axios";

const ORDER_API_URL = "http://localhost:8082/api/order";

export async function getOrders() {

    const response = await axios.get(ORDER_API_URL);

    return response.data;
}

export async function createOrder(order) {

    const response = await axios.post(
        ORDER_API_URL,
        order
    );

    return response.data;
}


export async function updateOrder(order) {

    const response = await axios.put(
        ORDER_API_URL,
        order
    );

    return response.data;
}


export async function deleteOrder(orderId) {

    await axios.delete(
        `${ORDER_API_URL}/${orderId}`
    );

}