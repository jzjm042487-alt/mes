
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLLJJCKGLJCSJWH558bEntity } from './dgmomglljjckgljcsjwh558bentity';
import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLLJJCKGLCKXXD4D5Entity } from './dgmomglljjckglckxxd4d5entity';

@NgEntity({
    originalCode: "DGMOMGLHQYKCYJPZ",
    nodeCode: "dgmomglhqykcyjpzs",
    allowEmpty: true
})
export class Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZEntity extends Entity {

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
        originalDataField: 'MomInventoryUpperLimit',
        dataField: 'momInventoryUpperLimit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryUpperLimit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryUpperLimit: string;

    @NgField({
        originalDataField: 'MomInventoryLowerLimit',
        dataField: 'momInventoryLowerLimit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryLowerLimit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryLowerLimit: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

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
        originalDataField: 'MomConfigurationState',
        dataField: 'momConfigurationState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomConfigurationState',
    })
    momConfigurationState: any;

    @NgObject({
        dataField: 'momMaterialId',
        originalDataField: 'MomMaterialId',
        type: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLLJJCKGLJCSJWH558bEntity
    })
    momMaterialId: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLLJJCKGLJCSJWH558bEntity;
    @NgObject({
        dataField: 'momWareHouseId',
        originalDataField: 'MomWareHouseId',
        type: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLLJJCKGLCKXXD4D5Entity
    })
    momWareHouseId: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLLJJCKGLCKXXD4D5Entity;
}