#I have included both of the questions in this one program
# James Joy
# Cisc 179
import tkinter as tk

class MyApp:
    def __init__(self):
        self.main_window = tk.Tk()
        self.label1 = tk.Label(self.main_window, text = "Programming is fun!")
        self.label1.pack(side = "left")
        self.label2 = tk.Label(self.main_window, text = "This is part of part2")
        self.label2.pack(side = "left")
        self.main_window.mainloop()

app = MyApp()
