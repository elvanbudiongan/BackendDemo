package repo

import models._


import play.api.db.slick.{HasDatabaseConfigProvider, DatabaseConfigProvider}
import scala.concurrent.{ ExecutionContext, Future}
import javax.inject._
import slick.jdbc.JdbcProfile
import slick.jdbc.PostgresProfile.api._
import java.util.UUID
import play.api.mvc._



@Singleton
class ItemRepository @Inject()(protected val dbConfigProvider: DatabaseConfigProvider)
(implicit ec: ExecutionContext) extends HasDatabaseConfigProvider
{
	def getAll(): Future[Seq[Item]] = db.run(items.result)
	def create(item: Item): Future[UUID] = db.run(items returning items.map(_.id) += item)
	def delete(id: UUID): Future[Int] = db.run(items.filter( items => items.id === id).delete)
	def search(name: String): Future[Seq[Item]] = db.run(
		items.filter(_.name.toLowerCase like s"%${name.toLowerCase}%").result
	)
}


