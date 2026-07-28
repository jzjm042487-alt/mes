
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'momPartTypeMomPartTypeMomPartTypeFieldValueChanged'
})
export class momPartTypeMomPartTypeMomPartTypeFieldValueChangedHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}