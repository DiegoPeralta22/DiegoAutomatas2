;Peralta Perez Luis Diego  
.model small
.stack
.data
MENSAJE DB 'mi amigo va bien'
.code

    mov ax,@data
    mov ds,ax
    mov es,ax

    mov si,0
    mov cx,16
    mov dx,2040H

label01:
    mov al,MENSAJE[si]
    out dx,al
    inc si
    inc dx
    loop label01

    mov ax,4C00H
    int 21H

end