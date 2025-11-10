from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Food Feedback")
root.geometry("300x250")

Label(root,text="Rate our food(1-5)").pack()
rating = Entry(root)
rating.pack()

Label(root,text="Did you like it?").pack()
like = IntVar()
Checkbutton(root, text="Yes", variable=like).pack()

Label(root,text="Comments").pack()
comment = Entry(root)
comment.pack()

def submit():
    msg = f"Rating: {rating.get()}\n"
    msg+= "Liked: Yes\n" if like.get() else "Liked: No\n"
    msg+= f"Comments: {comment.get()}"
    messagebox.showinfo("Feedback",msg)

Button(root, text="Submit", command=submit).pack(pady=8)

root.mainloop()