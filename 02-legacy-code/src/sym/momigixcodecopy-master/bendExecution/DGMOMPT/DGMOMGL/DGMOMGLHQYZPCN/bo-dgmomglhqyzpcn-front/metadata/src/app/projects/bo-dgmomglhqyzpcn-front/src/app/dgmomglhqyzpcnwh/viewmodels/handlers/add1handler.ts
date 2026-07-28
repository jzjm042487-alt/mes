
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ListDataService as ListDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService11 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'Add1'
})
export class Add1Handler extends CommandHandler {
    constructor(
        public _ListDataService1: ListDataService1,
        public _StateMachineService11: StateMachineService11
    ) {
        super();
    }

    schedule() {
        this.addTask('append', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ListDataService1, 'append', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/transitionAction}'
                    ];
            return this.invoke(this._StateMachineService11, 'transit', args, context);
        });

        this.addLink('append', 'transit', `1==1`);
    }
}