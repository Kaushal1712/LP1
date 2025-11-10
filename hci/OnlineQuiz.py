from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Online Quiz")
root.geometry("350x220")

Label(root, text = "Q1: Who won the ICC T20 World Cup 2024?").pack(pady=5)

ans = StringVar(value="")

for text, val in [("India","I"), ("Australia","A"), ("England","E"), ("South Africa","S")]:
    Radiobutton(root,text=text, variable=ans,value=val).pack(anchor="w")

def check():
    messagebox.showinfo("Result", "✅ Correct!" if ans.get() == "I" else "❌ Wrong!")

Button(root,text="Submit",command=check).pack(pady=10)

root.mainloop()