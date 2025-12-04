import tkinter as tk
from tkinter import messagebox
import pandas as pd
import os


def process_csv():
    file_path = os.path.join("ImportFile", "Dow Jones Stocks February.csv") #Edit first argument as needed for directory

    try:
        df = pd.read_csv(file_path)
        df = df.iloc[:, 1:] #Exclude date column
        stock_names = df.columns.tolist()


        stock_summary = {}
        for stock in stock_names:
            stock_summary[stock] = {
                "High": df[stock].max(),
                "Low": df[stock].min()
            }


        result_text = "Stock High & Low Prices:\n\n"
        for stock, data in stock_summary.items():
            result_text += f"{stock}: High = {data['High']}, Low = {data['Low']}\n"


        messagebox.showinfo("Stock High & Low Prices", result_text)

    except Exception as e:
        messagebox.showerror("Error", f"Could not process CSV file:\n{e}")


root = tk.Tk()
root.title("Stock Price Analyzer")

process_button = tk.Button(root, text="Analyze Stock Prices", command=process_csv)
process_button.pack(pady=20)

root.mainloop()