from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Help")
root.geometry("350x230")

Label(root, text="Help & Support").pack()
t = Text(root, height=7, width=40)
t.pack()

t.insert(END,
"Save: Click Save\n"
"Login: Enter Username & Password\n"
"Forgot: Click 'Forgot?'\n"
"Contact support below.\n")

def contact():
    messagebox.showinfo("Contact", "Email: help@example.com")

Button(root, text="Contact Support", command=contact).pack()

root.mainloop()
