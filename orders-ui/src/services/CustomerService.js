import axios from "axios";
const CUSTOMER_API_URL = "http://localhost:8082/api/customer";

export async function createCustomer(customer) {

    const response = await axios.post(
        CUSTOMER_API_URL,
        customer
    );

    return response.data;
}