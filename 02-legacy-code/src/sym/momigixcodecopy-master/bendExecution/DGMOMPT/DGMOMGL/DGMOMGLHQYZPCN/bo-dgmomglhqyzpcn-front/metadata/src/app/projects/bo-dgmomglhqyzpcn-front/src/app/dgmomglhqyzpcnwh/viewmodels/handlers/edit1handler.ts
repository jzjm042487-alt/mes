
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { StateMachineService as StateMachineService11 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'Edit1'
})
export class Edit1Handler extends CommandHandler {
    constructor(
        public _StateMachineService11: StateMachineService11
    ) {
        super();
    }

    schedule() {
        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/transitionAction}'
                    ];
            return this.invoke(this._StateMachineService11, 'transit', args, context);
        });

    }
}