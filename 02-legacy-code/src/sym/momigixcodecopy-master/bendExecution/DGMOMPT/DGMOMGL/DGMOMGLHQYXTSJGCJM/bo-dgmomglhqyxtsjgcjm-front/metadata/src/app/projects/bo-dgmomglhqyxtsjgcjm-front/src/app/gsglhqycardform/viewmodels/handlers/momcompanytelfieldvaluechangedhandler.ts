
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'momCompanyTelFieldValueChanged'
})
export class momCompanyTelFieldValueChangedHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}