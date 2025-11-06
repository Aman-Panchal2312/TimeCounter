import axios from "axios";

const API_URL = "http://localhost:8080"; // Spring Boot base URL

export const getTimer = () => axios.get(`${API_URL}`); // GET all timers
export const createTimer = (data) => axios.post(`${API_URL}`, data); // POST new timer
export const updateTimer = (id, data) => axios.put(`${API_URL}/id?id=${id}`, data); // PUT update timer
export const deleteTimer = (id) => axios.delete(`${API_URL}/id?id=${id}`); // DELETE timer
export const resetTimer = (id) => axios.put(`${API_URL}/reset?id=${id}`); // PUT reset timer
