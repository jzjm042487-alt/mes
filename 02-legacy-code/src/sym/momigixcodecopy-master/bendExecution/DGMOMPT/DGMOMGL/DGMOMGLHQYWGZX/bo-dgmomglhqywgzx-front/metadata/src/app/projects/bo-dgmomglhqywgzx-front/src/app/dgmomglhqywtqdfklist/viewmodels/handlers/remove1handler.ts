
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DataGridService as DataGridService1 } from '@farris/command-services';
import { ListDataService as ListDataService1 } from '@farris/command-services';
import { CardDataService as CardDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'Remove1'
})
export class Remove1Handler extends CommandHandler {
    constructor(
        public _DataGridService1: DataGridService1,
        public _ListDataService1: ListDataService1,
        public _CardDataService1: CardDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('remove', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/currentId}', 
                '{COMMAND~/params/ifSave}', 
                '{COMMAND~/params/successMsg}'
                    ];
            return this.invoke(this._ListDataService1, 'remove', args, context);
        });

        this.addTask('uncheckDeletedRows', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/currentId}'
                    ];
            return this.invoke(this._DataGridService1, 'uncheckDeletedRows', args, context);
        });

        this.addTask('refreshAfterRemoving', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/refreshCommandName}', 
                '{COMMAND~/params/refreshCommandFrameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refreshAfterRemoving', args, context);
        });

        this.addTask('update', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'update', args, context);
        });

        this.addLink('remove', 'uncheckDeletedRows', `1==1`);
        this.addLink('uncheckDeletedRows', 'refreshAfterRemoving', `1==1`);
        this.addLink('refreshAfterRemoving', 'update', `1==1`);
    }
}