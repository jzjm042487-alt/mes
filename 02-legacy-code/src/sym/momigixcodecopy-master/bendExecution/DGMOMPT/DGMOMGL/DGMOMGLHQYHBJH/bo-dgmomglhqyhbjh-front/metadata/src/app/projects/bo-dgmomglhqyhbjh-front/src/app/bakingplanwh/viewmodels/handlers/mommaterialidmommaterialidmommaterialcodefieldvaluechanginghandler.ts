
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChanging'
})
export class momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChangingHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}