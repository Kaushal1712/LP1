from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Sign Up Window")
root.geometry("350x300")

Label(root,text="Name").pack()
name_e = Entry(root)
name_e.pack()

Label(root,text="Email").pack()
email_e = Entry(root)
email_e.pack()

Label(root,text="Password").pack()
pw_e = Entry(root, show="*")
pw_e.pack()

Label(root, text= "Confirm Password").pack()
cpw_e = Entry(root,show="*")
cpw_e.pack()

agree = IntVar()
Checkbutton(root, text = "I agree to the Terms", variable=agree).pack(pady=5)

def signup():
    if not agree.get():
        messagebox.showwarning("Warning", "Please accept the Terms.")
    elif pw_e.get()!=cpw_e.get():
        messagebox.showerror("Error","Passwords do not match")
    else:
        messagebox.showinfo("Success",f"Welcome , {name_e.get()}!")

Button(root, text = "Create Account",command=signup).pack(pady=8)

root.mainloop()