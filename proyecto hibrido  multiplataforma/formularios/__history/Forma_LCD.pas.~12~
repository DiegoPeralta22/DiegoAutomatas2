unit Forma_LCD;

interface

uses
  Winapi.Windows, Winapi.Messages, System.SysUtils, System.Variants, System.Classes, Vcl.Graphics,
  Vcl.Controls, Vcl.Forms, Vcl.Dialogs, Vcl.Imaging.pngimage, Vcl.ExtCtrls,
  Vcl.StdCtrls, ShellAPI,MMSystem;

type
  TFormaLCD = class(TForm)
    Panel1: TPanel;
    Image1: TImage;
    Image2: TImage;
    Panel2: TPanel;
    editPrograma: TEdit;
    editTexto: TEdit;
    Label1: TLabel;
    Label2: TLabel;
    memoAsm: TMemo;
    laHora: TLabel;
    btonCerrar: TButton;
    btnExportar: TButton;
    Label4: TLabel;
    Image3: TImage;
    procedure btonCerrarClick(Sender: TObject);
    procedure btnExportarClick(Sender: TObject);
    procedure FormActivate(Sender: TObject);
  private
    { Private declarations }
  public
    { Public declarations }
    emu86,enter,APOSTROFE,INICIO,FIN, programa: String;
    Archivo: TextFile;
    prog, mensaje:String;
  end;

var
  FormaLCD: TFormaLCD;

implementation

{$R *.dfm}

procedure TFormaLCD.btnExportarClick(Sender: TObject);
begin
          Try
      prog:= 'C:\Users\bobal\Desktop\automatas2\PruebasEnsamblador'+editPrograma. Text+'.asm';
      mensaje:= EditTexto. Text;
        IF (Length (prog) <>0) AND (Length(mensaje) <>0) THEN
        BEGIN
          emu86 :=' .MODEL SMALL'+ENTER+
             '.Stack'+enter+
             '.data'+enter+
            'CADENA DB '+APOSTROFE+
            EditTexto. Text+APOSTROFE+ENTER+
            '.CODE'+ENTER+ENTER+
            INICIO +ENTER+ENTER+
            'MOV DX, 2040H' +ENTER+
            'MOV SI, 0'+ENTER+
            'MOV AL, CADENA[SI] ' +ENTER+
            'OUT DX, AL'+ENTER+ FIN;

            //Creacion de archivos
            AssignFile(Archivo,prog);
            Rewrite(Archivo);
            Write(Archivo,emu86);
            laHora.Caption :='Hora de envio'+TimeToStr(now);
            sndPlaySound('C:\Users\bobal\Downloads\tintintin.wav',SND_FILENAME or SND_ASYNC);
            closeFile(Archivo);
            MemoAsm.Lines.LoadFromFile(prog);
            //
            ShellExecute(FormaLCD.handle,nil,pChar(prog),nil,nil,SW_SHOWNORMAL);
            END
            ELSE
            BEGIN
               showMessage('Favor de proporcionar los datos');
            END




  except

    showMessage('Error al generar el archivo LCD .asm');



  End;  //try
end;

procedure TFormaLCD.btonCerrarClick(Sender: TObject);
begin
         cloSe;
end;

procedure TFormaLCD.FormActivate(Sender: TObject);
begin
    enter := #13#10;
    APOSTROFE :='''';
    INICIO := 'MOV AX,DATA'+ENTER+
              'MOV DS,AX'+ENTER;

    FIN:='MOV AX,4C00H'+ENTER+
         'INT 21H'+ENTER+
         'END';
    Programa:='';

end;

end.
