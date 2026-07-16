;Peralta Perez Luis Diego  -PRUEBA LCD
.model small
.stack
.data
MENSAJE DB 'cu cu puma'
.code

    mov ax,@data
    mov ds,ax
    mov es,ax

    mov si,0
    mov cx,10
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