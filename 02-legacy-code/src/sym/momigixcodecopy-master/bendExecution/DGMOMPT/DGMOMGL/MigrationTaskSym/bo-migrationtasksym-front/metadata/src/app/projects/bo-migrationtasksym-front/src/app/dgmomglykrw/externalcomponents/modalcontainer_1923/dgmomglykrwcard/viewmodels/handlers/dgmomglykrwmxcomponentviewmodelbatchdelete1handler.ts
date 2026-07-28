
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DataGridService as DataGridService1 } from '@farris/command-services';
import { SubListDataService as SubListDataService1 } from '@farris/command-services';
import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomglykrwmxcomponentviewmodelbatchDelete1'
})
export class Modalcontainer1923dgmomglykrwcarddgmomglykrwmxcomponentviewmodelbatchDelete1Handler extends CommandHandler {
    constructor(
        public _DataGridService1: DataGridService1,
        public _SubListDataService1: SubListDataService1,
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('removeChildrenByIds', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ids}', 
                '{COMMAND~/params/successMsg}'
                    ];
            return this.invoke(this._SubListDataService1, 'removeChildrenByIds', args, context);
        });

        this.addTask('uncheckDeletedRows', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ids}'
                    ];
            return this.invoke(this._DataGridService1, 'uncheckDeletedRows', args, context);
        });

        this.addTask('queryChild', (context: CommandContext) => {
            const args = [
                '', 
                ''
                    ];
            return this.invoke(this._ListDataService1, 'queryChild', args, context);
        });

        this.addLink('removeChildrenByIds', 'uncheckDeletedRows', `1==1`);
        this.addLink('uncheckDeletedRows', 'queryChild', `1==1`);
    }
}