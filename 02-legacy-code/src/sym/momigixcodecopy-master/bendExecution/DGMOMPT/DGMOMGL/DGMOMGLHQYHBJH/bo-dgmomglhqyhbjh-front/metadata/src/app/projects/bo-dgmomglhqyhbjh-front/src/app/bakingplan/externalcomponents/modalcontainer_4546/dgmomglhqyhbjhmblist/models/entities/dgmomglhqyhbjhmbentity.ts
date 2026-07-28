
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBMXEntity } from './dgmomglhqyhbjhmbmxentity';
import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLCKXX0f7aEntity } from './dgmomglljjckglckxx0f7aentity';

@NgEntity({
    originalCode: "DGMOMGLHQYHBJHMB",
    nodeCode: "dgmomglhqyhbjhmbs",
    allowEmpty: true
})
export class Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomTemplateName',
        dataField: 'momTemplateName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTemplateName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTemplateName: string;

    @NgField({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgList({
        dataField: 'dgmomglhqyhbjhmbmxs',
        originalDataField: '',
        type: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBMXEntity

    })

    dgmomglhqyhbjhmbmxs: EntityList<Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBMXEntity>;
    @NgObject({
        dataField: 'momWareHouseId',
        originalDataField: 'MomWareHouseId',
        type: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLCKXX0f7aEntity
    })
    momWareHouseId: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLCKXX0f7aEntity;
}