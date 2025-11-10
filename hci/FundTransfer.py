from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Fund Transfer")
root.geometry("300x250")

Label(root, text="From Account").pack()
from_acc = Entry(root); from_acc.pack()

Label(root, text="To Account").pack()
to_acc = Entry(root); to_acc.pack()

Label(root, text="Amount").pack()
amt = Entry(root); amt.pack()

def transfer():
    msg = f"₹{amt.get()} transferred!\nFrom: {from_acc.get()}\nTo: {to_acc.get()}"
    messagebox.showinfo("Transaction", msg)

Button(root, text="Transfer", command=transfer).pack(pady=10)
root.mainloop()
