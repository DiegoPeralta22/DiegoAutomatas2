;Peralta Perez Luis Diego
.model small
.stack
.data
       a DW 4;dw : define word: 16 bits
       b dw 2;
       r dw 0
.code 

    mov ax,@data
    mov ds,ax
    mov es,ax       

    mov ax,a   ;mover hacia ax el contenido de a
    mov bx,b
    
   ; add a,b    ;sumar a+b
    
    add ax,bx   ;ax :ax+bx
    mov r,ax
    
end    