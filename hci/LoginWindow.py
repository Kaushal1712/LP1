from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Login Window")
root.geometry("300x200")

Label(root,text="Username").pack()
u = Entry(root)
u.pack()

Label(root,text="Password").pack()
p = Entry(root,show="*")
p.pack()

def login():
    if u.get() == "admin" and p.get() == "1234":
        messagebox.showinfo("Login","Login Successful!")
    else:
        messagebox.showerror("Login","Invalid username or password") 

Button(root, text="Login", command=login).pack(pady=10)

root.mainloop()