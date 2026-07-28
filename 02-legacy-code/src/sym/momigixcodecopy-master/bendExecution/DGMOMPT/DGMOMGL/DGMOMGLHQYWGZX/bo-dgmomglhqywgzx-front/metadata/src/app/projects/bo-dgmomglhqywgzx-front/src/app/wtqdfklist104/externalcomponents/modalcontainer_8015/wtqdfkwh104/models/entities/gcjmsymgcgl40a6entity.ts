
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkshopId",
    nodeCode: "momWorkshopId"
})
export class Modalcontainer8015wtqdfkwh104GCJMSYMGCGL40a6Entity extends Entity {

    @NgField({
        originalDataField: 'MomWorkshopId',
        dataField: 'momWorkshopId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopId.MomWorkshopId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshopId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWorkshopId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopId.MomWorkshopId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshopId_ID: string;

    @NgField({
        originalDataField: 'MomFactoryCode',
        dataField: 'momWorkshopId_MomFactoryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopId.MomWorkshopId_MomFactoryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshopId_MomFactoryCode: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momWorkshopId_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopId.MomWorkshopId_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshopId_MomFactoryName: string;

    @NgField({
        originalDataField: 'MomFactoryShortName',
        dataField: 'momWorkshopId_MomFactoryShortName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopId.MomWorkshopId_MomFactoryShortName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshopId_MomFactoryShortName: string;

}