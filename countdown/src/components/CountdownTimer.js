import React, { useState, useEffect } from "react";
import { createTimer, getTimer, updateTimer, deleteTimer } from "../api";

const CountdownTimer = () => {
  const [timers, setTimers] = useState([]);
  const [formData, setFormData] = useState({ name: "", targetDateTime: "" });
  const [message, setMessage] = useState("");

  useEffect(() => {
    fetchTimers();
  }, []);

  // ⏳ Update remaining time every second
  useEffect(() => {
    const interval = setInterval(() => {
      setTimers((prev) =>
        prev.map((t) => ({
          ...t,
          remaining: getRemainingTime(t.targetDateTime),
        }))
      );
    }, 1000);
    return () => clearInterval(interval);
  }, []);

  const getRemainingTime = (targetDateTime) => {
    const now = new Date().getTime();
    const target = new Date(targetDateTime).getTime();
    const diff = target - now;
    if (diff <= 0) return "⏰ Time's up!";

    const days = Math.floor(diff / (1000 * 60 * 60 * 24));
    const hours = Math.floor((diff / (1000 * 60 * 60)) % 24);
    const minutes = Math.floor((diff / (1000 * 60)) % 60);
    const seconds = Math.floor((diff / 1000) % 60);
    return `${days}d ${hours}h ${minutes}m ${seconds}s`;
  };

  const fetchTimers = async () => {
    try {
      const res = await getTimer();
      const updated = res.data.map((t) => ({
        ...t,
        remaining: getRemainingTime(t.targetDateTime),
      }));
      setTimers(updated);
    } catch (err) {
      console.error(err);
    }
  };

  const handleCreate = async () => {
    const { name, targetDateTime } = formData;
    if (!name || !targetDateTime) return setMessage("Please fill all fields");

    try {
      const formattedDate = new Date(targetDateTime).toISOString();
      const res = await createTimer({ name, targetDateTime: formattedDate });
      setTimers([
        ...timers,
        { ...res.data, remaining: getRemainingTime(res.data.targetDateTime) },
      ]);
      setMessage("✅ Timer created successfully!");
      setFormData({ name: "", targetDateTime: "" });
    } catch (err) {
      console.error(err);
      setMessage("❌ Error creating timer!");
    }
  };

  const handleEdit = (timer) => {
    setFormData({
      name: timer.name,
      targetDateTime: timer.targetDateTime.slice(0, 16), // for datetime-local
      editId: timer.id,
    });
  };

  const handleUpdate = async () => {
    const { name, targetDateTime, editId } = formData;
    if (!editId) return setMessage("Select a timer to update");
    if (!name || !targetDateTime) return setMessage("Please fill all fields");

    try {
      const formattedDate = new Date(targetDateTime).toISOString();
      const res = await updateTimer(editId, {
        name,
        targetDateTime: formattedDate,
      });
      setTimers((prev) =>
        prev.map((t) =>
          t.id === editId
            ? { ...res.data, remaining: getRemainingTime(res.data.targetDateTime) }
            : t
        )
      );
      setMessage("✅ Timer updated successfully!");
      setFormData({ name: "", targetDateTime: "" });
    } catch (err) {
      console.error(err);
      setMessage("❌ Error updating timer!");
    }
  };

  const handleDelete = async (id) => {
    try {
      await deleteTimer(id);
      setTimers(timers.filter((t) => t.id !== id));
      setMessage("🗑️ Timer deleted successfully!");
    } catch (err) {
      console.error(err);
      setMessage("❌ Error deleting timer!");
    }
  };

  return (
    <div className="max-w-5xl mx-auto mt-10 p-6 bg-white shadow-lg rounded-2xl">
      <h2 className="text-2xl font-bold mb-6 text-center text-indigo-600">Countdown Timers</h2>

      <div className="flex flex-col md:flex-row gap-3 justify-center mb-5">
        <input
          type="text"
          placeholder="Enter timer name"
          value={formData.name}
          onChange={(e) => setFormData({ ...formData, name: e.target.value })}
          className="border p-2 rounded w-full md:w-1/3"
        />
        <input
          type="datetime-local"
          value={formData.targetDateTime}
          onChange={(e) =>
            setFormData({ ...formData, targetDateTime: e.target.value })
          }
          className="border p-2 rounded w-full md:w-1/3"
        />
        {!formData.editId ? (
          <button
            onClick={handleCreate}
            className="bg-indigo-600 text-white px-4 py-2 rounded hover:bg-indigo-700"
          >
            Add Timer
          </button>
        ) : (
          <button
            onClick={handleUpdate}
            className="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600"
          >
            Update Timer
          </button>
        )}
      </div>

      {message && <p className="text-center text-green-600 mb-4">{message}</p>}

      <table className="min-w-full border-collapse border border-gray-300 text-center">
        <thead className="bg-gray-100">
          <tr>
            <th className="border p-2">#</th>
            <th className="border p-2">Name</th>
            <th className="border p-2">Target Date & Time</th>
            <th className="border p-2">Remaining</th>
            <th className="border p-2">Actions</th>
          </tr>
        </thead>
        <tbody>
          {timers.length > 0 ? (
            timers.map((t, index) => (
              <tr key={t.id || index} className="hover:bg-gray-50">
                <td className="border p-2">{index + 1}</td>
                <td className="border p-2 font-semibold">{t.name}</td>
                <td className="border p-2">
                  {new Date(t.targetDateTime).toLocaleString()}
                </td>
                <td className="border p-2 text-indigo-600 font-medium">
                  {t.remaining}
                </td>
                <td className="border p-2 space-x-2">
                  <button
                    onClick={() => handleEdit(t)}
                    className="bg-yellow-500 text-white px-3 py-1 rounded hover:bg-yellow-600"
                  >
                    Edit
                  </button>
                  <button
                    onClick={() => handleDelete(t.id)}
                    className="bg-red-600 text-white px-3 py-1 rounded hover:bg-red-700"
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="5" className="text-gray-500 p-4">
                No timers found
              </td>
            </tr>
          )}
        </tbody>
      </table>
    </div>
  );
};

export default CountdownTimer;
